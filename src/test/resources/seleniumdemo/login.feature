Feature:Login to DemoBlaze Application
       Background: Given User is on Login page
                   When User clicks Login Link
                   

       @ValidCredentials
       Scenario:Login with valid credentials
          When User enters username as "2k22aids14@kiot.ac.in"
          And User should enters password as "janani@123"
          Then User should able to view Welcome username
        
       @InValidCredentials
        Scenario:Login with Invalid Username
          
          When  User enters username as "ABCDEF"
          And User should enters password as "janani@123"
          Then User should able to view Alert Popup Message 
         
        @InValidpassword
        Scenario:Login with Invalid Password
          
          When  User enters username as "ZZZZZZZZZZ"
          And User should enters password as "123145"
          Then User should able to view Alert Popup Message