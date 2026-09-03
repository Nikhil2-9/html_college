class Cuboid{
    int l,b,h;
    Cuboid(){
        l=b=h=0;
    }
    Cuboid(int s){
        l=b=h=s;
    }
    Cuboid(int len,int br,int ht){
        l=len;
        b=br;
        h=ht;
    }
    int volume(){
        return l*b*h;
    }
    int volume(int s){
        l=b=h=s;
        return l*b*h;
    }
    int volume(int l,int b, int h){
        this.l=l;
        this.b=b;
        this.h=h;
        return(this.l*this.b*this.h);
    }

public static void main(String[]args){
    Cuboid c1=new Cuboid();
    Cuboid c2=new Cuboid(10);
    Cuboid c3=new Cuboid(5,10,15);
    System.out.println("Volume: "+c1.volume());
    System.out.println("Volume: "+c2.volume());
    System.out.println("Volume: "+c3.volume());
    System.out.println("Volume: "+c1.volume(10));
    System.out.println("Volume: "+c1.volume(10,20,30));
}
}