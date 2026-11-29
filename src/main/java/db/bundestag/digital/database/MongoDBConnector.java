package db.bundestag.digital.database;

import com.mongodb.ErrorCategory;

import com.mongodb.MongoWriteException;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import db.bundestag.digital.exceptions.DatabaseException;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * MongoDBConnector class for defining all properties of database and implements AutoCloseable.
 */
public class MongoDBConnector implements AutoCloseable{
    private final MongoClient client;
    private final MongoDatabase database;

    /**
     * Creates a MongoDB client from a configuration file.
     * @param configFile path to the configuration file
     * @throws DatabaseException if the configuration file cannot be read
     */
    public MongoDBConnector(Path configFile) throws DatabaseException {
        Properties config = new Properties();
        try (BufferedReader reader = Files.newBufferedReader(configFile)){
            config.load(reader);
        }
        catch (IOException e){
            throw new DatabaseException("Configuration file could not be read.", e);
        }
        this.client = MongoClients.create(config.getProperty("mongo.uri"));
        this.database = this.client.getDatabase(config.getProperty("mongo.database"));
    }
    /**
     * Inserts a document into a collection.
     * @param collectionName name of the collection
     * @param document document to insert
     * @return {@code true} if inserted, or {@code false} if the key already exists
     */
    public boolean insertIfAbsent(String collectionName, Document document) {
        try {
            database.getCollection(collectionName).insertOne(document);
            return true;
        } catch (MongoWriteException e) {
            if (e.getError().getCategory() == ErrorCategory.DUPLICATE_KEY) {
                return false;
            }
            throw e;
        }
    }
    /**
     * Finds documents matching a filter.
     * @param collectionName name of the collection
     * @param filter search filter
     * @return the matching documents
     */
    public List<Document> find(String collectionName, Bson filter){
        List<Document> result = new ArrayList<>();
         var filterResults = database.getCollection(collectionName).find(filter);
         for (Document filterResult : filterResults){
            result.add(filterResult);

         }
         return result;

    }
    /**
     * Counts documents matching a filter.
     * @param collectionName name of the collection
     * @param filter search filter
     * @return the number of matching documents
     */
    public long countDocuments(String collectionName, Bson filter){
        long size = database.getCollection(collectionName).countDocuments(filter);
        return size;

    }
    /**
     * Runs an aggregation pipeline.
     * @param collectionName name of the collection
     * @param pipeline aggregation stages
     * @return the resulting documents
     */
    public List<Document> aggregate(String collectionName, List<Bson> pipeline){
        List<Document> result = new ArrayList<>();
        var filterResults = database.getCollection(collectionName).aggregate(pipeline);
        for (Document filterResult : filterResults){
            result.add(filterResult);
        }
        return result;
    }


    /**
     * closes the MongoDB client.
     */
    @Override
    public void close(){
        client.close();
    }
}
