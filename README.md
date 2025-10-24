InventoryStruts2App

How to import to Eclipse:
1. Unzip this project into your workspace.
2. In Eclipse: File -> Import -> Existing Maven Projects -> select the unzipped folder.
3. Run on a Tomcat server (add to Server). The project uses H2 in-memory DB and initializes sample data on startup.

URLs:
- http://localhost:8080/InventoryStruts2App/ -> index
- /item-list, /inventory-list, /order-list, /report

Notes:
- Minimal Struts2 + JDBC example. JSPs use plain HTML.
