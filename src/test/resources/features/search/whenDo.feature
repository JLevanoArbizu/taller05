@whendo
Feature: WhenDO

  Scenario: create task
    Given admin is using whenDo
    When he creates a new task
      | title | JBGroup |
      | note  | note    |
    Then he should see the task "JBGroup"

  Scenario: delete task
    Given admin is using whenDo
    When he creates a new task
      | title | TaskToDelete |
      | note  | content      |
    And he deletes the task "TaskToDelete"
    Then he should not see the task "TaskToDelete"
