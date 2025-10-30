package CC.Encycloped.Abs.Scal.Physc.Colr;

import CC.COd.Finishd;

import CC.$.Q$Q.Int1$1;
import CC.Encycloped.Abs.Scal.Physc.Colr.Colr_Mixr.ARGB_SAm;
import CC.Encycloped.Abs.Scal.Physc.Colr.Colr_Mixr.RGB_SAm;
import CC.Math.Avrg;

import static CC.Math.Avrg.Ad_Avrg;
import static CC.Math.Calculatr.*;
import static CC.Math.Math_Plus.Proportn;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;
import static CC.List.BAs_ArA.ABC;
import static CC.List.BAs_ArA.ABCD;
import static CC.Encycloped.Abs.Org.Comput.Bi.Int_Byt_Modr.*;
import java.awt.Color;
import static java.awt.Color.*;
import static java.lang.Math.min;
import static java.util.concurrent.ThreadLocalRandom.current;
import java.util.List;

public class Colr
{
	@Finishd(Is_Finishd=true)
	public static Color New_Colr(int Colr)
	{return new Color(Colr,true);}

	//<editor-fold desc="LOc">
	@Finishd(Is_Finishd=true)
	public static void ARGB$LOc(int Colr,int[] LOc)
	{
		ABCD(LOc,Get_Byt0_As_Int(Colr),
				 Get_Byt1_As_Int(Colr),
				 Get_Byt2_As_Int(Colr),
				 Get_Byt3_As_Int(Colr));
	}
		@Finishd(Is_Finishd=true)
		public static int[] ARGB$LOc(int Colr)
		{
			int[] LOc=new int[4];

			ARGB$LOc(Colr,LOc);

			return LOc;
		}
	@Finishd(Is_Finishd=true)
	public static void RGB$LOc(int Colr,int[] LOc)
	{
		ABC(LOc,
			Get_Byt1_As_Int(Colr),
			Get_Byt2_As_Int(Colr),
			Get_Byt3_As_Int(Colr));
	}
		@Finishd(Is_Finishd=true)
		public static int[] RGB$LOc(int Colr)
		{
			int[] LOc=new int[3];

			RGB$LOc(Colr,LOc);

			return LOc;
		}
	@Finishd(Is_Finishd=true)
	public static int LOc$ARGB(int[] LOc)
	{return ABCD$Int(LOc);}
		@Finishd(Is_Finishd=true)
		public static int LOc$RGB(int[] LOc)
		{
			return AsMbl(
				LOc[0],
				LOc[1],
				LOc[2]);
		}
	//</editor-fold>

	//<editor-fold desc="ShAd">
	@Finishd(Is_Finishd=true)
	public static int ShAd(
		int R,int G,int B,int A,
		double Britnes_R,double Britnes_G,double Britnes_B)
	{
		return ABCD$Int(
			A,
			Gar_Chanl_Valid((int)(R*Britnes_R)),
			Gar_Chanl_Valid((int)(G*Britnes_G)),
			Gar_Chanl_Valid((int)(B*Britnes_B)));
	}
		@Finishd(Is_Finishd=true)
		public static int ShAd(
			int R,int G,int B,int A,
			double BrItnes)
		{
			return ShAd(
				R,G,B,A,
				BrItnes,BrItnes,BrItnes);
		}
		@Finishd(Is_Finishd=true)
		public static int ShAd(
			int Colr,
			double LItng_R,double LItng_G,double LItng_B)
		{
			return ShAd(
				Get_Byt1_As_Int(Colr),
				Get_Byt2_As_Int(Colr),
				Get_Byt3_As_Int(Colr),
				Get_Byt0_As_Int(Colr),
				LItng_R,
				LItng_G,
				LItng_B);
		}
			@Finishd(Is_Finishd=true)
			public static int ShAd(
				int Colr,
				float[] LItng)
			{
				return ShAd(Colr,
					LItng[0],
					LItng[1],
					LItng[2]);
			}
			@Finishd(Is_Finishd=true)
			public static int ShAd(
				int Colr,
				double LItng)
			{
				return ShAd(
					Colr,
					LItng,LItng,LItng);
			}
	//</editor-fold>
	public static Color MAk_Litng_Colr(double R,double G,double B)
	{
		return new Color(
			(int)Gar_Chanl_Valid(R*255),
			(int)Gar_Chanl_Valid(G*255),
			(int)Gar_Chanl_Valid(B*255));
	}

	public static Color ClEr=new Color(0,0,0,0);
	public static Color[] Colr_Axis(Color A,Color B)
	{return new Color[]{A,B};}
	@Finishd(Is_Finishd=true)
	public static Color[]
		BW_Axis=Colr_Axis(black,white),
		RB_Axis=Colr_Axis(red,blue),
		YP_Axis=Colr_Axis(yellow,magenta),
		OG_Axis=Colr_Axis(orange,green)
	;
	@Finishd(Is_Finishd=true)
	public static   int Chanl_1$255(float ValU)
	{return (int)(ValU*255);}
	@Finishd(Is_Finishd=true)
	public static float Chanl_255$1(  int ValU)
	{return		  ValU/255F;}
	@Finishd(Is_Finishd=true)
	public static byte Gar_Chanl_Valid(byte ValU)
	{return ConfIn(ValU,(byte)0,(byte)255);}
	@Finishd(Is_Finishd=true)
	public static int Gar_Chanl_Valid(int ValU)
	{return ConfIn(ValU,0,255);}
	@Finishd(Is_Finishd=true)
	public static double Gar_Chanl_Valid(double ValU)
	{return ConfIn(ValU,0,255);}
		@Finishd(Is_Finishd=true)
		public static int AsMbl(byte A,byte R,byte G,byte B)
		{return ABCD$Int(A,R,G,B);}
		@Finishd(Is_Finishd=true)
		public static int AsMbl(int A,int R,int G,int B)
		{return ABCD$Int(A,R,G,B);}
		@Finishd(Is_Finishd=true)
		public static int AsMbl(byte R,byte G,byte B)
		{return AsMbl((byte)255,R,G,B);}
		@Finishd(Is_Finishd=true)
		public static int AsMbl(int R,int G,int B)
		{return AsMbl(255,R,G,B);}
	//<editor-fold desc="SGet_Chanl">
	public static int Get_R(int Colr)
	{return Get_Byt1(Colr);}
		public static float Get_R_(int Colr)
		{return Chanl_255$1(Get_R(Colr));}
	public static int Get_G(int Colr)
	{return Get_Byt2(Colr);}
		public static float Get_G_(int Colr)
		{return Chanl_255$1(Get_G(Colr));}
	public static int Get_B(int Colr)
	{return Get_Byt3(Colr);}
		public static float Get_B_(int Colr)
		{return Chanl_255$1(Get_B(Colr));}
	public static int Get_A(int Colr)
	{return Get_Byt0(Colr);}
		public static float Get_A_(int Colr)
		{return Chanl_255$1(Get_A(Colr));}

	public static int Set_R(int Colr,int R)
	{return Set_Byt1(Colr,R);}
		public static Color Set_R(Color Colr,int R)
		{return New_Colr(Set_Byt1(Colr.getRGB(),R));}

		public static int Set_R(int Colr,float R)
		{return Set_R(Colr,Chanl_1$255(R));}
			public static Color Set_R(Color Colr,float R)
			{return Set_R(Colr,Chanl_1$255(R));}

	public static int Set_G(int Colr,int G)
	{return Set_Byt2(Colr,G);}
		public static Color Set_G(Color Colr,int G)
		{return New_Colr(Set_Byt2(Colr.getRGB(),G));}

		public static int Set_G(int Colr,float G)
		{return Set_G(Colr,Chanl_1$255(G));}
			public static Color Set_G(Color Colr,float G)
			{return Set_G(Colr,Chanl_1$255(G));}

	public static int Set_B(int Colr,int B)
	{return Set_Byt3(Colr,B);}
		public static Color Set_B(Color Colr,int B)
		{return New_Colr(Set_Byt3(Colr.getRGB(),B));}

		public static int Set_B(int Colr,float B)
		{return Set_B(Colr,Chanl_1$255(B));}
			public static Color Set_B(Color Colr,float B)
			{return Set_B(Colr,Chanl_1$255(B));}

	public static int Set_A(int Colr,int A)
	{return Set_Byt0(Colr,A);}
		public static Color Set_A(Color Colr,int A)
		{return New_Colr(Set_Byt0(Colr.getRGB(),A));}

		public static int Set_A(int Colr,float A)
		{return Set_A(Colr,Chanl_1$255(A));}
			public static Color Set_A(Color Colr,float A)
			{return Set_A(Colr,Chanl_1$255(A));}

	public static int ScAl_A(int  Colr,float			A)
	{
//		out.println(Get_A_(Colr));
//		out.println(A);
//		out.println( Get_A(Set_A(	  Colr,Get_A_(Colr)*A))+"l,k");
		return			   Set_A(	  Colr,Get_A_(Colr)*A);}
		public static Color ScAl_A(Color Colr,float	   A)
		{return new   Color(ScAl_A(		 Colr.getRGB(),A));}
	//</editor-fold>
	//< editor-fold desc="Tran">
	public static int Tran(int Bak,int Fro,float Tran)
	{
		return AsMbl(Proportn(Get_Byt1_As_Int(Bak),Get_Byt1_As_Int(Fro),Tran),
					 Proportn(Get_Byt2_As_Int(Bak),Get_Byt2_As_Int(Fro),Tran),
					 Proportn(Get_Byt3_As_Int(Bak),Get_Byt3_As_Int(Fro),Tran));
	}
		public static int Tran(int Bak,int Fro)
		{return Tran(Bak,Fro,Chanl_255$1(Get_Byt0_As_Int(Fro)));}
	public static int Tran_(int Bak,int Fro,float Tran)
	{
		return ABCD$Int(min(Get_Byt0_As_Int(Bak)+Get_Byt0_As_Int(Fro),255 ),
				   Proportn(Get_Byt1_As_Int(Bak),Get_Byt1_As_Int(Fro),Tran),
				   Proportn(Get_Byt2_As_Int(Bak),Get_Byt2_As_Int(Fro),Tran),
				   Proportn(Get_Byt3_As_Int(Bak),Get_Byt3_As_Int(Fro),Tran));
	}
		public static int Tran_(int Bak,int Fro)
		{return Tran_(Bak,Fro,Get_Byt0_As_Int(Fro)/255F);}
	public static int Tran__(int Bak,int Fro,float Tran)
	{
		return ABCD$Int(Get_Byt0_As_Int(Bak),
			   Proportn(Get_Byt1_As_Int(Bak),Get_Byt1_As_Int(Fro),Tran),
			   Proportn(Get_Byt2_As_Int(Bak),Get_Byt2_As_Int(Fro),Tran),
			   Proportn(Get_Byt3_As_Int(Bak),Get_Byt3_As_Int(Fro),Tran));
}
		public static int Tran__(int Bak,int Fro)
		{return Tran__(Bak,Fro,Get_Byt0_As_Int(Fro)/255F);}
	public static int Tran___(int Bak,int Fro,float Proportn)
	{
		return ABCD$Int(Proportn(Get_Byt0_As_Int(Bak),Get_Byt0_As_Int(Fro),Proportn),
						Proportn(Get_Byt1_As_Int(Bak),Get_Byt1_As_Int(Fro),Proportn),
						Proportn(Get_Byt2_As_Int(Bak),Get_Byt2_As_Int(Fro),Proportn),
						Proportn(Get_Byt3_As_Int(Bak),Get_Byt3_As_Int(Fro),Proportn));
	}
		public static int Tran___(int Bak,int Fro,int Proportn)
		{return Tran___(Bak,Fro,Proportn/255F);}
	//</editor-fold>
	// <editor-fold desc="Mix">
	@Finishd(Is_Finishd=true)
	public static int Mix_Chanl(int A,int B)
	{return (A+B)/2;}
	public static final Colr_Mixr Norml_Mixr=(ARGB_SAm)Avrg::Ad_Avrg,
											 Material_Mixr=new RGB_SAm()
											 {
												 @Override
												 public int Mix_A(int A,int B,int Num)
												 {return A+B;}
												 @Override
												 public int Mix_R(int A,int B,int Num)
												 {return Ad_Avrg(A,B,Num);}
												 @Override
												 public int AsMbl(int A,int R,int G,int B)
												 {return RGB_SAm.super.AsMbl(Gar_Chanl_Valid(A),R,G,B);}
											 };
	//</editor-fold desc="Mix">

	//<editor-fold desc="HSB">
	public static float[] RGB$HSB(int R,int G,int B,float[] HSB)
	{return RGBtoHSB(R,G,B,HSB);}
		public static float[] RGB$HSB(int R,int G,int B)
		{return RGB$HSB(R,G,B,null);}
	public static float[] RGB$HSB(int Colr,float[] HSB)
	{
		return RGB$HSB(Get_R(Colr),
					   Get_G(Colr),
					   Get_B(Colr),
					   HSB);
	}
		public static float[] RGB$HSB(int Colr)
		{return RGB$HSB(Colr,null);}
	public static float Mov_HSB(float ValU,float Vectr)
	{return (ValU+Vectr)%1F;}
	//</editor-fold>
	//<editor-fold desc="Invrt">
	public static int Swap_RG(int Colr)
	{
		return AsMbl(Get_A(Colr),
					 Get_G(Colr),
					 Get_R(Colr),
					 Get_B(Colr));
	}
	public static int Swap_RB(int Colr)
	{
		return AsMbl(Get_A(Colr),
					 Get_B(Colr),
					 Get_G(Colr),
					 Get_R(Colr));
	}
	public static int Swap_GB(int Colr)
	{
		return AsMbl(Get_A(Colr),
					 Get_R(Colr),
					 Get_B(Colr),
					 Get_G(Colr));
	}
	public static int Invrt_Hu(int Colr)
	{
		float[] HSB=RGB$HSB(Colr);

		return Set_A(Colr,HSBtoRGB(
			Mov_HSB(HSB[0],.5f),
			HSB[1],
			HSB[2]));
	}
	public static int Invrt_SatrAtn(int Colr)
	{
		float[] HSB=RGB$HSB(Colr);

		return Set_A(Colr,HSBtoRGB(
			HSB[0],
			Mov_HSB(HSB[1],.5f),
			HSB[2]));
	}
	public static int Invrt_BrItns(int Colr)
	{
		float[] HSB=RGB$HSB(Colr);

		return Set_A(Colr,HSBtoRGB(
			HSB[0],
			HSB[1],
			Mov_HSB(HSB[2],.5f)));
	}
	//</editor-fold>

	public static Color
		Ultraviolet=new Color(
			128,128,255,128
			//255,0,0,128
		),
		DRkn=new Color(0,0,0,128)
	;

	//<editor-fold desc="Shufl_Colr">
	public static int Shufl_Colr_Int(ThreadLocalRandom Shuflr)
	{return Shuflr.nextInt();}
		public static int Shufl_Colr_Int()
		{return Shufl_Colr_Int(current());}
	public static Color Shufl_Colr(ThreadLocalRandom Shuflr)
	{return New_Colr(Shufl_Colr_Int(Shuflr));}
		public static Color Shufl_Colr()
		{return Shufl_Colr(current());}
	//</editor-fold>

	public static Color Aply(Int1$1 Mod,int Colr)
	{return New_Colr(Mod.Int1$1(Colr));}
		public static Color Aply(Int1$1 Mod,Color Colr)
		{return Aply(Mod,Colr.getRGB());}
	//<editor-fold desc="Modd_Colrg">
	@Finishd(Is_Finishd=true)
	public static void Modd_Colrg_ArA(Color[] Colrg,Color Colr,Int1$1 Mod,int Num)
	{
		if(Num>0)
		{
			Colrg[0]=Colr;
			for(int IndX=1;
				IndX<Num;
				IndX+=1)
			{
				Colr=Aply(Mod,Colr);
				Colrg[IndX]=Colr;
			}
		}
	}
		@Finishd(Is_Finishd=true)
		public static Color[] Modd_Colrg_ArA(Color Colr,Int1$1 Mod,int Num)
		{
			Color[] Colrg=new Color[Num];
			Modd_Colrg_ArA(Colrg,Colr,Mod,Num);

			return Colrg;
		}
	@Finishd(Is_Finishd=true)
	public static void Modd_Colrg_List(List<Color> Colrg,Color Colr,Int1$1 Mod,int Num)
	{
		if(Num>0)
		{
			Colrg.add(Colr);
			for(int IndX=1;
				IndX<Num;
				IndX+=1)
			{
				Colr=Aply(Mod,Colr);
				Colrg.add(Colr);
			}
		}
	}
		@Finishd(Is_Finishd=true)
		public static List<Color> Modd_Colrg_List(Color Colr,Int1$1 Mod,int Num)
		{
			List<Color> Colrg=new ArrayList<>(Num);
			Modd_Colrg_List(Colrg,Colr,Mod,Num);

			return Colrg;
		}
	//</editor-fold>
}