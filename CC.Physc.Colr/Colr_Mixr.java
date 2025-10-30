package CC.Encycloped.Abs.Scal.Physc.Colr;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import java.awt.Color;
import static CC.Encycloped.Abs.Scal.Physc.Colr.Colr.*;

public interface Colr_Mixr
{
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	int Mix_A(int A,int B,int Num);
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	int Mix_R(int A,int B,int Num);
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	int Mix_G(int A,int B,int Num);
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	int Mix_B(int A,int B,int Num);
	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default	 int AsMbl(int A,int R,int G,int B)
	{return Colr.AsMbl(A,R,G,B);}
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default int Mix(int A,int B)
	{
		return AsMbl(Mix_A(Get_A(A),Get_A(B),2),
					 Mix_R(Get_R(A),Get_R(B),2),
					 Mix_G(Get_G(A),Get_G(B),2),
					 Mix_B(Get_B(A),Get_B(B),2));
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default Color Mix(Color A,Color B)
		{return New_Colr(Mix(A.getRGB(),B.getRGB()));}
	@Finishd(Is_Finishd=true)
	default int Mix_Colr(int... Colrg)
	{
		int Colr_Num=Colrg.length,
			A=0,R=0,
			G=0,B=0;
		for(int Colr:Colrg)
		{
			A=Mix_A(A,Get_A(Colr),Colr_Num);
			R=Mix_R(R,Get_R(Colr),Colr_Num);
			G=Mix_G(G,Get_G(Colr),Colr_Num);
			B=Mix_B(B,Get_B(Colr),Colr_Num);
		}

		return AsMbl(A,R,G,B);
	}
		@Finishd(Is_Finishd=true)
		default int Mix_Colr(Color... Colrg)
		{
			int Colr_Num=Colrg.length,
				A=0,R=0,
				G=0,B=0;
			for(Color Colr_Object:Colrg)
			{
				int Colr=Colr_Object.getRGB();

				A=Mix_A(A,Get_A(Colr),Colr_Num);
				R=Mix_R(R,Get_R(Colr),Colr_Num);
				G=Mix_G(G,Get_G(Colr),Colr_Num);
				B=Mix_B(B,Get_B(Colr),Colr_Num);
			}

			return AsMbl(A,R,G,B);
		}

	interface RGB_SAm
	  extends Colr_Mixr
	{
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default int Mix_G(int A,int B,int Num)
		{return Mix_R(A,B,Num);}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default int Mix_B(int A,int B,int Num)
		{return Mix_R(A,B,Num);}
	}
	interface ARGB_SAm
	  extends  RGB_SAm
	{
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default int Mix_A(int A,int B,int Num)
		{return Mix_R(A,B,Num);}
	}
}