package onlineStore.exceptions;

public class SectionExeption extends  Exception {
    public void noSection(){
        System.out.println("Такої секції немає");
    }
    public void SectionPrint(){
        System.out.println("Ця секція вже сушествует");
    }
}
