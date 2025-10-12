import org.example.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestSolution {

    @Test
    public void test1 (){
        String source = "Pig Latin is used in schools to teach language constructs. It's helpful for people to learn new things!";
        String expected = "ig-Pay atin-Lay is-way used-way in-way ools-schay o-tay each-tay anguage-lay onstructs-cay. It's-way elpful-hay or-fay eople-pay o-tay earn-lay ew-nay ings-thay!";

        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test
    public void test2 (){
        String source = "pig latin";
        String expected = "ig-pay atin-lay";

        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test
    public void test3 (){
        String source = "Pig   Latin";
        String expected = "ig-Pay   atin-Lay";

        Assertions.assertEquals(expected, Solution.solution(source));
    }

    @Test
    public void test4 (){
        String source = "My fave song is 99 luftballoons";
        String expected = "y-May ave-fay ong-say is-way 99 uftballoons-lay";

        Assertions.assertEquals(expected, Solution.solution(source));
    }


}
