# Run dynamoDB locally on port 8001 before starting the application.
**To do so:**
1. Go to the directory that contains ```DynamoDBLocal.jar``` downloaded from Week 6 Lab
2. Run ```java -Djava.library.path=./DynamoDBLocal_lib -jar DynamoDBLocal.jar -sharedDb -port 8001``` (works in cmd or unix terminal)
3. IF in PowerShell then run ```java "-Djava.library.path=./DynamoDBLocal_lib" -jar DynamoDBLocal.jar -sharedDb -port 8001``` instead
4. Voila, you're good to go

_TLDR: just follow Week 6 lab_
