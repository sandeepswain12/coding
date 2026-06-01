package java8.constructorrefrence;
class Sample{
    Sample(){
        System.out.println("Sample Constructor call");
    }
}
interface Interf{
    public Sample get();
}
public class ConstrucotRef {
    Interf i = ()-> new Sample();
    Sample s = i.get();
    Interf i1 = Sample::new;
    Sample s1 = i1.get();
}
