## Exercise 3 - Profiles of the Bundestag Members

In this exercise I wrote a Java program for processing data about members of the German Bundestag and their speeches. The program reads the data from json file and saves it to mongoDB. I can search the data using the console menu and export data as HTML.

## Executing the program

The project requires Java 21, Maven and MongoDB. I create a file named `mongodb.properties` in the project folder and add the connection address in `mongo.uri` and the database name in `mongo.database`. Then I open the project in IntelliJ as a Maven project and execute the `Main` class.





## Menu

- **1 – Import Data** reads the members and speeches from a JSON file. Pressing Enter at the file prompt uses mdb_speeches.json.
- **2 – Export Data** generates an HTML overview. Hitting Enter at the file prompt saves it as visitenkarten.html.
- **3 – Other operations on imported Data** I can search for members by party, ID or age. I can see and count speeches too.
- **0 – Quit** closes the program.


## Project structure

`FileReader` reads the JSON file and creates objects for the members and their speeches. `Factory` handles imports, queries, and exports. It uses `MongoDBConnector` to access the database. Members and speeches are stored in separate collections. Each speech is linked to its speaker by ID.

For the HTML export, members are grouped by the `partei` field in the dataset. Within each group, members with the most speeches appear first. `HtmlExporter` creates a profile card with each member’s name and date of birth. The speech list can be expanded below the card. Each speech shows its text, date, legislative period, and agenda item.

The class diagram is in the `uml` folder.