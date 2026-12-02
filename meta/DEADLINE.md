# Project 4: API App (`cs1302-api-app`)

## Application Description
**Space & Culinary Explorer** is a JavaFX desktop application that lets users explore real-time spaceflight news and international dishes without writing code. Users switch between two dedicated tabs—one for the **Spaceflight News API** and one for **TheMealDB API**—interacting with custom input panes and visual result viewers featuring live web images (`ImageView`) and structured metadata labels.

## APIs Used

### 1. Spaceflight News API (v4)
* **Public-APIs Category:** Science & Math
* **Request URL Format:** `https://api.spaceflightnewsapi.net/v4/articles/?search={topic}&limit={limit}`
* **Authentication:** None required (no OAuth or API key).
* **Rate Limits:** Fair-use throttling on the public v4 endpoint. Handled via request tracking and a 1.5-second cooldown communicated in the bottom status bar.

### 2. TheMealDB API
* **Public-APIs Category:** Food & Drink
* **Search URL Format:** `https://www.themealdb.com/api/json/v1/1/search.php?s={dish}`
* **Authentication:** None required (uses the public v1 endpoint; no OAuth or personal credentials).
* **Rate Limits:** Standard fair-use throttling on the public v1 endpoint. Handled via request counting and a 1.5-second cooldown communicated in the bottom status bar.

## What I Learned
* Architecting modular JavaFX custom components (`SpaceInputPane`, `SpaceVisualPane`, `MealInputPane`, `MealVisualPane`) that cleanly separate input controls from visual presentation.
* Executing non-blocking HTTP GET requests with `java.net.http.HttpClient` on daemon threads and updating UI nodes safely via `Platform.runLater`.
* Parsing complex JSON responses into typed Java POJOs using `Gson.fromJson` and `@SerializedName` annotations.
