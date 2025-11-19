# QuizGame

## Project Description
QuizGame is een eenvoudige interactieve quiz applicatie geschreven in Java. Het spel test de algemene kennis van de speler met een reeks vragen over wetenschap, geografie, geschiedenis en funfacts. De gebruiker typt de antwoorden in de console, waarna het programma controleert of het correct is, zelfs als er meerdere juiste opties bestaan.

### Belangrijke kenmerken
- Ondersteunt meerdere correcte antwoorden per vraag (bijvoorbeeld `"nigeria|nigeriaans voetbalteam|naija"`).  
- Geeft directe feedback per vraag: “Goed!” of “Fout! Het juiste antwoord is …”.  
- Houdt een score bij en toont het resultaat zowel als **aantal correcte antwoorden** als **percentage**.  
- Geeft motivatiefeedback op basis van de score:
  - 100% → “Uitstekend!”  
  - 80–99% → “Goed gedaan!”  
  - 60–79% → “Meh”  
  - <60% → “Je bent een noob!”  
- Gemakkelijk uitbreidbaar: nieuwe vragen en antwoorden kunnen eenvoudig worden toegevoegd aan de arrays.  

### Doelgroep
Beginners tot gevorderde Java-enthousiastelingen die willen experimenteren met loops, arrays en conditionals.

## Installatie
1. Zorg dat [Java JDK](https://www.oracle.com/java/technologies/javase-downloads.html) geïnstalleerd is.  
2. Download of clone dit project.  
3. Open een terminal en navigeer naar de map waar `QuizGame.java` staat.  
4. Compileer de code:

## Gebruik

Typ het antwoord in de console en druk op Enter.

Meerdere correcte antwoorden worden ondersteund door het gebruik van | in het antwoord-array.

Na alle vragen wordt de score weergegeven samen met een percentage en bijbehorende feedback.

Voorbeelden van vragen

"Hoeveel botten heeft het menselijk lichaam?" → 206

"Welk team wordt ook wel de Super Eagles genoemd?" → nigeria, nigeriaans voetbalteam of naija

"Wat is het enige voedingsmiddel dat nooit bederft?" → honing

"Wat is de grootste vogel die niet kan vliegen?" → struisvogel
   ```bash
   javac QuizGame.java
