                              Module -3 Create Order Service
                              
 Step -1 => create a spring boot project in the name of order-service,its a simple microservice for orders(order-service), 
         Make sure below dependencies are added in spring initializer and check that in pom.xml file
           1.Eureka Discovery client(Spring cloud discovery)
           2.Spring data JPA
           3.Spring Web
           4.MySql driver
           5.Spring Boot DevTools
           6.Spring Reactive web
           7.Lombok
 
 Step -2 => Follow previous step of configure application.properties, change port into 8082 and db into order_db_m
 Step -3 => make sure @EnableDiscoveryClient given for main springboot class 
 Step -4 => create neccessary packages enitity,repository,controller then create respective classes
 Step -5 => Once controller class done with mapping methods , check requests in Post man, make sure eureka, product service are runs before order service, now eurekha registered with two instance of order-service and product-service, follow next step for module-4 to create api-gateway-service
 
 