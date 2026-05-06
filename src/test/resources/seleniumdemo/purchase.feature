Feature:Purchase to DemoBlaze Application
       Background: Given User is on cart page

       @Purchase
       Scenario:Purchase the Product from the cart page
          Then User should able to view product with Pic,Title ,Price and Place Order 
          When User clicks place order button
          And user should able to see details filling page
          Then Users enters Name as "Janani"
          And Users enters Country as "India"
          And Users enters City as "Salem"
          And Users enters Credit card as "897654321987"
          Then User enters Month as "5"
          And Users enters Year as "2026"
          Then User should able to view Id number with Ok button
          

          
         