docker run -d \
  --name cd-database \
  -p 3306:3306 \
  -e MYSQL_ROOT_PASSWORD=root_password_2026 \
  -e MYSQL_DATABASE=certificate_of_deposit_db \
  mysql:8.0


  curl -X POST http://localhost:8089/api/v1/certificates-of-deposit \
  -H "Content-Type: application/json" \
  -d '{"customerName": "Le Duong Dinh Xuan", "principalAmount": 50000000.0, "annualInterestRate": 6.8, "termInMonths": 18}'