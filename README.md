# author-history-api

A simple API that returns an author's about and article titles.

## How to run

You only need Java 17 or newer and an internet connection.

**1. Get the code**

```
git clone https://github.com/Manjit110/author-history-api.git
cd author-history-api/
```

**2. Start the app**

Option A: run it directly

```
Windows:       .\mvnw.cmd spring-boot:run
Mac or Linux:  sh mvnw spring-boot:run
```

Option B: build a jar file and run it

```
Windows:       .\mvnw.cmd clean package
Mac or Linux:  sh mvnw clean package

java -jar target/author-history-api-0.0.1-SNAPSHOT.jar
```

You can also open the project in IntelliJ or any compiler and run `AuthorHistoryApplication.java`.

**3. Try it**

Open this in a browser:

```
http://localhost:8080/api/author-history?authorName=epaga
```

Press `Ctrl + C` in the terminal to stop the app.

## Known limitations

- Pages are fetched one by one, so authors with many pages will be slower.
- If the external API fails, the request fails. There are no retries.
- Results are not cached, so every request calls the external API again.
- The author's about and article titles are fetched one after the other. Calling both at the same time (asynchronously) would be faster.
- If something fails, the response only shows a general error message. Custom response headers could show the exact reason, such as a timeout or an external API error.

## AI tools used
ChatGPT. For Syntax and Debugging.
