import requests  # To make HTTP requests

# Get weather data for London from a free API
response = requests.get("https://api.weatherapi.com/v1/current.json?key=YOUR_API_KEY&q=London")

# Convert the JSON text → Python dictionary
data = response.json()

# Access specific information from the JSON
print("City:", data["location"]["name"])
print("Temperature (°C):", data["current"]["temp_c"])
print("Condition:", data["current"]["condition"]["text"])

