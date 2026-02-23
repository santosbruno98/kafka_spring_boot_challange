// Instructions to build and run the project

// build the project

docker compose up --build

// run the project

localhost:8080/sum?a=5&b=3

localhost:8080/subtract?a=5&b=3

localhost:8080/multiply?a=5&b=3 

localhost:8080/divide?a=5&b=3

// check the apache kafka entries

localhost:9092/admin/topics/calculation-request

localhost:9092/admin/topics/calculation-response


