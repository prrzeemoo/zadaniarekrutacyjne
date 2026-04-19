Feature: Wybranie telefonu z listy ofert

  Scenario Outline: Dodanie telefonu do koszyka i weryfikacja
    Given Otwieram przegladarke i przechodze na strone "https://www.t-mobile.pl"
    When Z gornej belki wybieram "Sklep"
    And Klikam "Bez abonamentu" z sekcji "Smartfony"
    And Klikam na urzadzenie o nazwie "<nazwa_urzadzenia>"
    And Zapamietuje cene produktu
    And Klikam "Dodaj do koszyka"
    Then Widoczna jest strona koszyka
    And Cena urzadzenia w koszyku zgadza sie z cena ze strony produktu
    When Przechodze na strone glowna T-Mobile
    And Klikam w "Koszyk"
    Then Koszyk zawiera urzadzenie "<nazwa_urzadzenia>"

    Examples:
      | nazwa_urzadzenia   |
      | Samsung Galaxy A57 |
