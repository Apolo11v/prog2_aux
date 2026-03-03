package anime;
public class Principal {

    public static void main(String[] args) {
        Anime n1=new Anime("evagelion","ciencia ficcion", 26);
        Anime n2=new Anime("Death Note","thriller psicologico", 37);
        System.out.println("+++++++++ANIME++++++++");
        System.out.println(n1);
        System.out.println(n2);
        
        System.out.println("\n+++++++++TELEVISOR++++++");
        Televisor v1=new Televisor("LG",4,"oled");
        Televisor v2=new Televisor("Samsung",8,"ips");
        System.out.println(v1);
        System.out.println(v2);
        
        System.out.println("\n++++++++++INSTRUMENTO+++++++");
        Instrumento i1 = new Instrumento("Guitarra", "Madera", "Cuerda");
        Instrumento i2 = new Instrumento("Trompeta", "Metal", "Aire");
        System.out.println(i1);
        System.out.println(i2);
        
    }
    
}
