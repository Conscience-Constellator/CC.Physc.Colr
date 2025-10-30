package CC.Encycloped.Abs.Scal.Physc.Colr;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import static CC.Math.Format.*;
import static CC.Math.IntrpolAt.ScAl_FlOt;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.concurrent.ThreadLocalRandom;
import org.jetbrains.annotations.NotNull;

public class Colr_Plus extends Color implements
	Colr_Itrbl,
	Colr_Itr
{
	/*
	public static final Clas_Rap Class=Init_StRt(Colr_Plus.class,
		Clas_Rap.class);
	/*Dep ?done*/

	public int Val;
		public void Set_Val(int Val){this.Val=Val;}
		@Override public int getRGB(){return Val;}
	public static Color Shuf_Col(){return new Color(ThreadLocalRandom.current().nextInt(0,255),ThreadLocalRandom.current().nextInt(0,255),ThreadLocalRandom.current().nextInt(0,255));}
	public static int Shufl_Colr_Int(){return ThreadLocalRandom.current().nextInt();}

	public static byte A(int Colr){return (byte)(Colr>>24&0xff);}
	public static int Set_Opac(int Colr,byte Set){return Colr&-1|(Set&0xff)>>24;}
	public static int Set_Opac_Ret(int Colr,byte Set)
	{
		byte[] ARGB=new byte[]{(byte)(Colr>>24),(byte)(Colr>>16),(byte)(Colr>>8),(byte)Colr};
		ARGB[3]=Set;

		return ByteBuffer.wrap(ARGB).getInt();
	}
	public static int Incres_Opacit(int Colr,byte Incres){return Set_Opac(Colr,Ad_U_L((byte)(Colr>>24&0xff),Incres));}
	public static int Decres_Opacit(int Colr,byte Decres){return Set_Opac(Colr,Sub_U_L((byte)(Colr>>24&0xff),Decres));}

	public static byte R(int Colr){return (byte)(Colr>>16&0xff);}
	public static int Set_R(int Colr,byte Set){return Colr&-1|(Set&0xff)>>16;}
	public static int Set_R_Ret(int Colr,byte Set)
	{
		byte[] ARGB=new byte[]{(byte)(Colr>>24),(byte)(Colr>>16),(byte)(Colr>>8),(byte)Colr};
		ARGB[2]=Set;

		return ByteBuffer.wrap(ARGB).getInt();
	}
	public static int Incres_R(int Colr,byte Incres){return Set_R(Colr,Ad_U_L((byte)(Colr>>16&0xff),Incres));}
	public static int Decres_R(int Colr,byte Decres){return Set_R(Colr,Sub_U_L((byte)(Colr>>16&0xff),Decres));}

	public static byte G(int Colr){return (byte)((Colr<<8)&0xFF000000);}
	public static short G_Short(int Colr){return (short)((Colr>>8)&0x0000FF00);}
	public static int Set_G(int Colr,byte Set){return Colr&-1|(Set&0xff)>>8;}
	public static int Set_G_Ret(int Colr,byte Set)
	{
		byte[] ARGB=new byte[]{(byte)(Colr>>24),(byte)(Colr>>16),(byte)(Colr >> 8), (byte)Colr};
		ARGB[1]=Set;

		return ByteBuffer.wrap(ARGB).getInt();
	}
	public static int Incres_G(int Colr,byte Incres){return Set_G(Colr,Ad_U_L((byte)(Colr>>8&0xff),Incres));}
	public static int Decres_G(int Colr,byte Decres){return Set_G(Colr,Sub_U_L((byte)(Colr>>8&0xff),Decres));}

	public static byte B(int Colr){return (byte)(Colr&0xff);}
	public static int Set_B(int Colr,byte Set){return Colr&-256|Set&0xff;}
	public static int Set_B_Retrn(int Colr,byte Set)
	{
		byte[] ARGB=new byte[]{(byte)(Colr>>24),(byte)(Colr>>16),(byte)(Colr>>8),(byte)Colr};
		ARGB[0]=Set;

		return ByteBuffer.wrap(ARGB).getInt();
	}
	public static int Incres_B(int Colr,byte Incres){return Set_B(Colr,Ad_U_L((byte)(Colr&0xff),Incres));}
	public static int Decres_Blu(int Colr,byte Decres){return Set_B(Colr,Ad_U_L((byte)(Colr&0xff),Decres));}

	public static int Opac_Prod(int Bak,int Fro)
	{
		int Colr=0;
		short A=A(Bak);
		float Opacit=ScAl_FlOt(255.0F,(float)(0|A(Fro>>24)&255),1.0F);
		float Thru=1.0F-Opacit;
		Colr=Set_R_Ret(Colr,Ad_U_L((byte)((int)((float)R(Bak)*Thru)),(byte)((int)((float)R(Fro)*Opacit))));
		Colr=Set_G_Ret(Colr,Ad_U_L((byte)((int)((float)G(Bak)*Thru)),(byte)((int)((float)G(Fro)*Opacit))));
		Colr=Set_B_Retrn(Colr,Ad_U_L((byte)((int)((float)B(Bak)*Thru)),(byte)((int)((float)B(Fro)*Opacit))));

		return Colr;
	}

	public static int Hu_Up(int Colr){return 0;}
	public static int Hu_Down(int Colr){return 0;}

	@NotNull public Iterator iterator(){return this;}

	public boolean hasNext(){return true;}

	public Object next(){return Val;}

	public Colr_Plus(int R,int G,int B)
	{super(R,G,B);}
	public Colr_Plus()
	{super(0,0,0,0);}
//	public Colr_Plus(int Val)
//	{this.Val=Val;}

//	static{Init_Nd(Colr_Plus.class);}
}