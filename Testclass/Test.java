/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Testclass;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class Test {
    
     @Test
     
public void testUsernameCorrectlyFormatted(){
    ProgPart1 app = new ProgPart1
    app.registerUser("Kyle","Smith","","","");
    assertEquals("Weclome Kyle,Smith it is great to see you.",app.checkUserName("ky_1"));
}

@Test
public void testUsernameIncorrectlyFormatted(){
    ProgPart1 app = new ProgPart1();
    assertEquals("Username is not correctly formatted;please ensure that your username contains an underscore and is no than five characters in length.",result);
}

@Test
public void testPasswordMeetsComlexity(){
    ProgPart1 app = new ProgPart1();
    String result = app.checkPasswordComlexity("Ch&&sec@ke99!");
    assertEquals("Password successfully capured",result);
    
}

@Test
public void testPasswordDoesNotMeetComlexity)(){
ProgPart1 app = new ProgPart1();
string result = app.checkPasswordComplexity("Password");
assertEquals("Password is not correctly formatted,please ensure that the password containat least 8 charcaters, a capital letter and a special character.",result);

}

@Test
public void testCellPhoneCorrect(){
    ProgPart1 app = new ProgPart1();
    String result = app.checkCellPhoneNumber("+27838968976");
    assertEquals("Cell phone number successfully captured",result);
}

@Test
public void testCellNumberIncorrect(){
    ProgPart1 app = new ProgPart1();
    String result = app.checkCellPhoneNumber("08966553");
    assertEquals("Cell phone number incorrectly formatted or does not conatin international code",result);
}

//====assertTrue/False test ====
@Test
public void testLoginSuccessful(){
    ProgPart1 app = new ProgPart1();
    app.registerUser("Test","User","te_1","Passw0rd!","+27812345678");
    assertTrue(app.loginUser("te_1","Passw0rd!"));
            
         
}
@Test
public void testLoginfaild(){
    ProgPart1 app = new ProgPart1();
    app.registerUser("Test","User","te_1","Passw0rd!","+27812345678");
    assertFalse(app.loginUser("wrong","wrong"));
    
}
    @Test
    public void testUsernameCorrectltyFormatted_True(){
    ProgPart1 app = new ProgPrat1();
    assertTrue(app.isUserNameValid("kyl_1"));
    
}
  @Test
    public void testUsernameIncorrectlyFormatted_False(){      
    ProgPart1 app = new ProgPart1();
    assertfalse(app.isUserNameValid("kyle!!!!"));
}
    @Test
    public void testPasswordMeetComlexity_true(){
    ProgPart1 app = new ProgPart1();
    assertTrue(app.isPasswordcomlexity("Ch&&secke99!"));

    
    }
    @Test
    public void testPassordDoesNotMeetComplexity_False(){
     ProgPart1 app = new ProgPart1();
     assertFalse(app.isPasswordComplexity("password"));        
    }
    @Test
    public void testCellNumberCorrect_True(){
        ProgPart app = new progPart();
        assertTrue(app.isCellNembervalid("+27838968976"));
        
    }
    @Test
    public void testCellNumberIncorrect_False(){
        ProgPart1 app = new ProgPart1();
        assertfalse(app.isCellnumbervalid("08966553"));
    }
    }
    
    



