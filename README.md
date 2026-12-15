# SP4-Skraldem-ndene

Mikkel Daniel Nilsson  
mini1009@stud.ek.dk

Liam Khawaja Franksen  
lifr1000@stud.ek.dk

Kadir T  
kate1000@stud.ek.dk

Kadir C  
muci1000@stud.ek.dk

Daniel A 
daah1001@stud.ek.dk

Christian B  
chby1000@stud.ek.dk

Funktionelle krav: 
Vores system skal hjælpe borgere med at finde en genbrugsplads og de rigtige containere til deres affald. Brugeren skal kunne lave en affaldsliste og få vist, hvor tingene skal afleveres.
Systemet har to brugerroller, gæst og administrator. Gæsten skal kunne bruge appen uden login. Administratoren skal logge ind for at kunne ændre genbrugspladsens containere.

Find en genbrugsplads

Brugeren skal kunne søge og vælge en genbrugsplads. Systemet skal vise pladsens navn og adresse. Systemet skal derefter tage udgangspunkt i containerne på den valgte plads.

Håndtér affaldslisten

Brugeren skal kunne oprette en ny affaldsliste eller indlæse en tidligere gemt liste. De skal kunne tilføje og fjerne affald, se hele listen og tømme den.
Systemet skal finde passende kategorier til affaldet. Hvis der mangler oplysninger, vil det indtastede waste fra brugeren automatisk blive sorteret af en AI. 

Find containere

Systemet skal vise de passende containere på en oversigt over den valgte genbrugsplads. Containerne skal fremhæves med farve og nummer, så brugeren kan finde dem.

Administration

Administratoren skal kunne tilføje, fjerne og flytte containere. Ved tilføjelse skal administratoren kunne angive nummer, kategori, farve og placering. Ændringerne skal gemmes, så brugerne ser de opdaterede oplysninger.

Sammenhænge og regler

En genbrugsplads har et navn, en adresse og flere containere. Hver container har én kategori, mens flere containere godt kan have samme kategori. Affaldets kategori bruges til at finde passende containere. Kun administratoren må ændre containerne.

