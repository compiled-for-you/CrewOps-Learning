Write-Host "Checking WireMock..."
Invoke-RestMethod http://localhost:8089/__admin/mappings | Out-Null
Write-Host "Checking backend..."
Invoke-RestMethod http://localhost:8081/api/crew/12345
Write-Host "Checking BFF..."
Invoke-RestMethod http://localhost:8080/api/crew/12345
