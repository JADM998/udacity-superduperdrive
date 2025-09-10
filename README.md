## Udacity project submission

This is my submission for the project SuperDuperDrive for Udacity Java Web App course.

### Project Structure

I would like to start with the project structure:

I've tried to follow MVC pattern shown int he course and also used other common approaches like Services, Constants, DTO, Converters etc... All the clases are in their respective folders.

There are 8 Controllers in total, there are 2 controllers that enhance experience: 

1. `RootController` is just a controller to redirect `'/'` path to `'/home'` 
2. `ErrorController` is the main serving point of the path `'/error'`

the package `controllers.home` include all controllers that help serve the home endpoints, and this includes `HomeController` and the controllers for Files, Notes and Credentials.

Finally `LoginController` and `SignupController` allow to serve `/login` and `/signup` endpoints. With the help of `config.SecurityConfig`.


### Testing

Main test clases are in the package `com.udacity.jwdnd.course1.cloudstorage`, all other files are just helper and utility classes to make testing more managable. I've tested that all test cases are compliant in local.

### Extras

There is a small property that Im using and is neccesary for the app to work, in `application.properties`, it is named `application.encryption-key` and is the master key for encryption. It just have to be 16, 24 or 32 bytes long and the default one is enough for the app to work.

For handling large files I just increased the size limit, since the link provided to consult was broken I tried to search for a suitable solution and increased the file size limit to 100 MB. This is also in `application.properties`

I also have to mention that I've included a new table `Credentials` and documented it in `/resources/schema.sql` since none was provided for that table.