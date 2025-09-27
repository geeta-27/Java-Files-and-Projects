package hashmap;

public class MyGenericClass<Thing extends Number, Thing1 extends Number>{
		Thing x;
		Thing1 y;
		MyGenericClass(Thing x, Thing1 y)
		{
			this.x=x;
			this.y=y;
		}
		public Thing1 getvalue()
		{
			return y;
		}
		public Thing getvalue1()
		{
			return x;
		}

}
