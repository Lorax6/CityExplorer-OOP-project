# VanEx
  The Vancouver Explorer app will help users (especially newcomer and/or tourists) to make a list of their favorite spots like 
  cafes, parks, shops, and events in Vancouver and display them on a board - *TravelBoard*.
  Users can add these (visited) locations with a name, photo(?), category, pricing and also add ratings. 
  Users can also add locations that they would like to visit. 
  The app would also give recommendations about similar spots using the ratings and pricing. 

## Vancouver Explorer - a personalized travel planning app for tourists in Vancouver

## User Stories
- As a user, I want to be able to **add** a location to my Travel board
- As a user, I want to be able to **view** the list of locations in my Travel board
- As a user, I want to be able to **select** a location in my TravelBoard and rate it on a scale of 1-5 stars 
- As a user, I want to be able to **get** locations from a specific category
- As a user, I want to be able to **mark** a location as visited in my Travel board
- As a user, I want to be able to **remove** a location from my Travel board
- As a user, I want to be able to **save** my data to a file
- As a user, I want to be able to **load** my data reload that state from saved file and resume exactly where I left off at some earlier time
- As a user, I want to be able to **view** the number of places I have visited and the number of places I need to visit
- As a user, I want to be able to **select** a location in my TravelBoard and view it in detail (show photo, category, pricing)

# Instructions for End User

- You can view the panel that displays the locations that have already been added to the travel board by clicking on the board tab on the left
- You can add a location to the travel board by navigating to the create tab and inputting alll the required fields and click add location
- You can filter the location by category navigating to the board tab and selecting a specific category
- You can locate my visual component by clicking the "Your next stop!" button
- You can save the state of my application by clicking the save button in the home tab
- You can reload the state of my application by clicking the load button in the home tab

 # Phase 4: Task 2

 Fri Nov 28 13:34:28 PST 2025
New travel board created: Tia's travelBoard

Fri Nov 28 13:34:32 PST 2025
Getting all locations from travel board

Fri Nov 28 13:34:33 PST 2025
New travel board created: Tia's travelBoard

Fri Nov 28 13:34:33 PST 2025
Added waves coffe with rating 6.0

Fri Nov 28 13:34:33 PST 2025
Added blue chip with rating 10.0

Fri Nov 28 13:34:33 PST 2025
Added canada place with rating 5.0

Fri Nov 28 13:34:57 PST 2025
Added Paris baguete with rating 6.0

Fri Nov 28 13:35:00 PST 2025
Getting all locations from travel board

Fri Nov 28 13:35:07 PST 2025
Getting locations in CAFE category

Fri Nov 28 13:35:13 PST 2025
Getting locations in EVENT category

Fri Nov 28 13:35:19 PST 2025
Getting locations in BEACH category

Fri Nov 28 13:35:22 PST 2025
Getting locations in PARK category

Fri Nov 28 13:35:23 PST 2025
Getting locations in PARK category

Fri Nov 28 13:35:40 PST 2025
Added Shawn mendes concert with rating 10.0

Fri Nov 28 13:35:45 PST 2025
Getting all locations from travel board

Fri Nov 28 13:35:56 PST 2025
Added Joji concert with rating 7.0

Fri Nov 28 13:35:59 PST 2025
Getting all locations from travel board

Fri Nov 28 13:36:03 PST 2025
Getting locations in EVENT category

# Phase 4: Task 3 

If I had more time to work on the project, I would implement the Observer pattern because currently, almost every method in TravelBoard calls the EventLog.getInstace().logEvent(...) and this creates a lot of duplicate code and is also prone to some errors because any new modification method could forget to log an event and result in wrong order or not logging the events entirely. If i apply the Observer patter, TravelBoard would be the subject/observable and notify all the observers i.e.EventLog when an event has occured. This way, I don't need to log in manually/hard code everytime a method does something. This refactoring result in decreased coupling and improves cohesion. 
