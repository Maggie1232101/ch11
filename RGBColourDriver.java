public class RGBColourDriver {
    public static void main(String[] args) {
        B3a();
    }
    public static void B3a() {
        for (int i = 0; i < 255; i += 255 / 5) {
            RGBColor grad = new RGBColor(255 - i, 0, i);
            System.out.println(grad.toHex());
        }
    }
    public static void B3b() {
        RGBColor c1 = new RGBColor(200, 100, 300);
        RGBColor c2 = c1;
        RGBColor c3 = new RGBColor(200, 100, 255);
        System.out.println(c1);
        System.out.println(c1 == c3);
        System.out.println(c1.equals(c3));
        c2.brighten(50);
        System.out.println(c1);
        RGBColor c4 = c1.mix(c3);
        System.out.println(c4);
        c4.inverse();
        System.out.println(c4.toHex());
        System.out.println(c1 == c2);
    }
    
    public static RGBColor darkest(RGBColor a, RGBColor b, RGBColor c){
		 if(a.brightness()<b.brightness() && a.brightness()<c.brightness()){
			 return a;
		 }
		 else if(b.brightness()<a.brightness() && b.brightness()<c.brightness()){
			 return b;
		 }else{
			 return c;
		 }
		
	}
}
