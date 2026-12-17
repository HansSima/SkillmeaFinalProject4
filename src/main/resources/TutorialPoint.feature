Feature: TutorialPoint

  #REQ-C1
  Scenario: Checkbox zakladni zaskrtavani
    Given Uzivatel je na strance tutorialpoint checkbox
    When Uzivatel klikne na tlacitko plus pro rozbaleni nabidky
    And Uzivatel zaklikne checkbox s id "c_bf_1"
    Then Uzivatel vidi zaskrtnuty box s id "c_bf_1"

  #REQ-C2
  Scenario: Checkbox zaskrtnuti vsech checkboxu
    Given Uzivatel je na strance tutorialpoint checkbox
    When Uzivatel klikne na tlacitko plus pro rozbaleni nabidky
    And Uzivatel zaklikne checkbox s id "c_bf_1"
    And Uzivatel zaklikne checkbox s id "c_bf_2"
    Then Uzivatel vidi zaskrtnuty box s id "c_bs_1"

 #REQ-C3
  Scenario: Checkbox hromadne odskrtnuti
    Given Uzivatel je na strance tutorialpoint checkbox
    When Uzivatel klikne na tlacitko plus pro rozbaleni nabidky
    And Uzivatel zaklikne checkbox s id "c_bs_1"
    Then Uzivatel vidi zaskrtnuty box s id "c_bf_1"
    And Uzivatel vidi zaskrtnuty box s id "c_bf_2"
    When Uzivatel zaklikne checkbox s id "c_bs_1"
    Then Uzivatel vidi odskrtnuty box s id "c_bf_1"
    Then Uzivatel vidi odskrtnuty box s id "c_bf_2"