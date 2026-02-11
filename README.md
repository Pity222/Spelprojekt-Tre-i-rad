# Tre i rad (Tic-Tac-Toe) – Java Spelprojekt

Ett enkelt och klassiskt **Tre i rad**-spel skrivet i Java. Två spelare turas om att placera **X** och **O** på en 3×3-ruta. Första spelaren som får tre i rad (horisontellt, vertikalt eller diagonalt) vinner. Om brädet blir fullt utan vinnare blir det oavgjort.

Spelet körs i terminalen och har stöd för att spela flera omgångar.

## Funktioner

- Klassiskt 3×3 Tre i rad-bräde
- Två mänskliga spelare (X och O)
- Tydlig numrering av positioner första gången
- Kontroll av ogiltiga drag
- Automatisk vinst-/oavgjort-kontroll
- Möjlighet att spela igen direkt efter varje omgång
- Enkel och tydlig terminal-utskrift

## Teknik

- **Språk**: Java
- Inga externa bibliotek – bara standard Java (Scanner, etc.)
- Objektorienterad struktur med separata klasser:
  - `Main` – hanterar spel-loopen och meny
  - `Board` – sköter brädet, utskrifter och vinstlogik
  - `Player` – hanterar spelarens drag

## Hur man kör spelet

1. Klona ner repot:
   ```bash
   git clone https://github.com/Pity222/Spelprojekt-Tre-i-rad.git
   
![Java](https://github.com/user-attachments/assets/9d3c7038-447f-47e5-ab57-f788e12816bc)
