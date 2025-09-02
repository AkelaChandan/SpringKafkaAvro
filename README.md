To run this project, you need to install Docker in your system 
and you have to run below command in terminal (go to path of your SpringBootproject before executing command):
	docker compose up -d
	
This will run all your docker services required for this project.

Once the project execution is completed you can stop your Docker services by using below command:
	docker compose down
	
Also, check below URL for Confluent page:
	http://localhost:9021/
	
	This will give you access to Confluent Dashboard to check all produced and Consumed messages on Topic and Partition with other details.

Use Below Details to send request to your controller that will further initiate to Produce message to Kafka Topic-

HTTP Method : POST
URL: localhost:8181/events
Sample RequestBody : 
					{
					    "id" : "UUIDSequence0001",
					    "firstName" : "Chandan",
					    "middleName" : "Kumar",
					    "lastName" : "Akela",
					    "emailId" : "myemail@gmail.com"
					}