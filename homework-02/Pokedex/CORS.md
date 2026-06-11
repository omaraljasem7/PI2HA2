# 1. Warum kann man mit den API-Testwerkzeugen wie cURL und [HTTPie](https://httpie.io) unabhängig von der SOP und den CORS-Einstellungen auf alle Webseiten zugreifen? Ist dies ein Sicherheitsrisiko beim Surfen im Internet? Begründen Sie Ihre Antwort.

SOP UND CORS sind Browser-Mechanisms um den user zu schützen, und zu verhindern
dass irgendwelche requests gemacht werden um Sessions und Cookies zu missbrauchen.

CORS ist zu finden nur bei Browsern, curl und httpie sind keine Browser und diese
Sicherheitsregel ist da nicht zu finden
