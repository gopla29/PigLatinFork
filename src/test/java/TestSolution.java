import org.example.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


/**[Gosia's review comments]
 * It's best for test case naming to be descriptive and meaningful - it helps a lot in understanding the test results at glance.
 * Some test cases were missing - consider the ones I've added and how they cover different scenarios from the task:
 * "Whitespace, capitalization, and punctuation should be honored and maintained in your final answer."
 **/

public class TestSolution {

    @Test
    public void test1() {
        String source = "Pig Latin is used in schools to teach language constructs. It's helpful for people to learn new things!";
        String expected = "ig-Pay atin-Lay is-way used-way in-way ools-schay o-tay each-tay anguage-lay onstructs-cay. It's-way elpful-hay or-fay eople-pay o-tay earn-lay ew-nay ings-thay!";

        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test
    public void test2() {
        String source = "pig latin";
        String expected = "ig-pay atin-lay";

        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test
    public void test3() {
        String source = "Pig   Latin";
        String expected = "ig-Pay   atin-Lay";

        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test
    public void test4() {
        String source = "My fave song is 99 luftballoons";
        String expected = "y-May ave-fay ong-say is-way 99 uftballoons-lay";

        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test
    public void testCommas() {
        String source = "Hello, world! How are you? I'm fine, thank you.";
        String expected = "ello-Hay, orld-way! ow-Hay are-way you-way? I'm-way ine-fay, ank-thay you-way.";

        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test
    public void testTrailingWhitespaces() {
        String source = "Hello world! ";
        String expected = "ello-Hay orld-way! ";

        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test 
    public void testEmptyString() {
        String source = "";
        String expected = "";
        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test 
    public void testNewLines() {
        String source = "Hello, world! How are you? I'm fine, thank you.\nHello, world! How are you? I'm fine, thank you.";
        String expected = "ello-Hay, orld-way! ow-Hay are-way you-way? I'm-way ine-fay, ank-thay you-way.\nello-Hay, orld-way! ow-Hay are-way you-way? I'm-way ine-fay, ank-thay you-way.";
        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test
    public void testSpecialCharacters() {
        String source = "Hello, world! How are you? I'm fine, thank you. @#$%^&*()_+=-`~";
        String expected = "ello-Hay, orld-way! ow-Hay are-way you-way? I'm-way ine-fay, ank-thay you-way. @#$%^&*()_+=-`~";
        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test
    public void testSemicolons() {
        String source = "This pig is big; it's very big.";
        String expected = "is-Thay ig-pay is-way ig-bay; it's-way ery-vay ig-bay.";
        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test
    public void testCapitalization() {
        String source = "Hello, World! How are YOU?";
        String expected = "ello-Hay, orld-Way! ow-Hay are-way YOU-way?";
        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test
    public void testTabs() {
        String source = "Hello\tWorld!";
        String expected = "ello-Hay\torld-Way!";
        Assertions.assertEquals(expected, Solution.solution(source));
    }
}
