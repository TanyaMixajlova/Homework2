//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println("dog=" + dog);
        System.out.println("cat=" + cat);
        System.out.println("paper=" + paper);
        dog = dog+4;
        cat = cat+4;
        paper = paper+4;
        System.out.println("dog=" + dog);
        System.out.println("cat=" + cat);
        System.out.println("paper=" + paper);
        dog = dog-3.5;
        cat = cat+1.6;
        paper = paper+7639;
        System.out.println("dog=" + dog);
        System.out.println("cat=" + cat);
        System.out.println("paper=" + paper);
        var friend = 19;
        System.out.println("friend=" + friend);
        friend = friend+2;
        System.out.println("friend=" + friend);
        friend = friend/7;
        System.out.println("friend=" + friend);
        var frog = 3.5;
        System.out.println("frog=" + frog);
        frog = frog*10;
        System.out.println("frog=" + frog);
        frog = frog/3.5;
        System.out.println("frog=" + frog);
        frog = frog+4;
        System.out.println("frog=" + frog);
        var boxerOne = 78.2;
        var boxerTwo = 82.7;
        var massBoxers= boxerOne + boxerTwo;
        System.out.println("Масса двух боксеров:" + massBoxers + "кг");
        var differenceBoxers = boxerOne - boxerTwo;
        System.out.println("Разница массы меджу двумя бойцами:" + Math.abs(differenceBoxers) + "кг");
        if (boxerOne > boxerTwo) {
            var remains=boxerOne%boxerTwo;
            System.out.println("remains:" + remains);
        } else {
            var remains=boxerTwo%boxerOne;
            System.out.println("remains:" + remains);
        };
        var employees = 640/8;
        System.out.println("Всего работников в компании — " + employees + " человек");
        var employees2 = employees+94;
        var times = employees2 * 8;
        System.out.println("Если в компании работает " + employees2 + " человек, то всего " + times + " часов работы может быть поделено между сотрудниками ");
    }
}