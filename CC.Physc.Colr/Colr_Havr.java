package CC.Encycloped.Abs.Scal.Physc.Colr;

import		  CC.COd.Finishd;
import		  CC.COd.Lin_DclAr;
import		  CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;
import static CC.Encycloped.Abs.Scal.Physc.Colr.Colr.New_Colr;

import		  CC.$.Q$Q.Int1$1;
import		  java.awt.*;

public interface Colr_Havr
{
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	Color Get_Colr();
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default int Get_ARGB()
		{return Get_Colr().getRGB();}
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	void  Set_Colr(Color Colr);
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void Set_Colr(int Colr)
		{Set_Colr(New_Colr(Colr));}
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default void Mod_Colr(Int1$1 Mod)
	{
		Set_Colr(
			new Color(
				Mod.Int1$1(
		Get_Colr().getRGB())));
	}

	class	   Colr_Havr_ConcrEt
	implements Colr_Havr
	{
		@Finishd(Is_Finishd=true)
		private Color Colr;
			@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			public final Color Get_Colr()
			{return Colr;}
			@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
			public void Set_Colr(Color Colr)
			{this.Colr=Colr;}
	}
	class	   Colr_Havr_Rapr
	implements Colr_Havr
	{
		@Finishd(Is_Finishd=true)
		private Colr_Havr
		   Rapd_Colr_Havr;
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			public Colr_Havr Get_Rapd_Colr_Havr()
			{return Rapd_Colr_Havr;}
			@Lin_DclAr
			public void Set_Rapd_Colr_Havr(Colr_Havr Rapd)
			{Rapd_Colr_Havr=Rapd;}

		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final Color Get_Colr()
		{return Rapd_Colr_Havr.Get_Colr();}
		@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void Set_Colr(Color Colr)
		{Rapd_Colr_Havr.Set_Colr(Colr);}

		@Finishd(Is_Finishd=true)
		public Colr_Havr_Rapr(Colr_Havr Rapd)
		{Set_Rapd_Colr_Havr(Rapd);}
	}
}