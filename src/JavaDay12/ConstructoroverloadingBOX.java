package JavaDay12;

public class ConstructoroverloadingBOX {
	
	double width,depth,height;
	
	ConstructoroverloadingBOX(){	//default constructor//1
		
		width=height=depth=0;
	}
	
	ConstructoroverloadingBOX(double w, double h,double d){//2
			width=w;
			height=h;
			depth=d;
	}
	
	ConstructoroverloadingBOX(double len){//3
		width=height=depth=len;
		
	}
	double volume() {
		return(width*height*depth);
	}
}
