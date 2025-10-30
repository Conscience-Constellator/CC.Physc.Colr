package CC.Encycloped.Abs.Scal.Physc.Colr;

import CC.$.Q$Q.Int1$1;
import		  CC.COd.Finishd;
import		  CC.COd.Lin_DclAr;
import		  CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import static CC.Encycloped.Abs.Scal.Physc.Colr.Colr.New_Colr;

import java.awt.Color;

public interface ShOn_Colr_Havr
		 extends	  Colr_Havr
{
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	Color Get_Colr_ShOn();
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=false)
		default int Get_ARGB_ShOn()
		{return Get_Colr().getRGB();}
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	void  Set_Colr_ShOn(Color Colr);
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default void Set_Colr_ShOn(int Colr)
		{Set_Colr_ShOn(New_Colr(Colr));}
	@Lin_DclAr @Neds_Ovrid(NEds=Nutrl) @Finishd(Is_Finishd=false)
	default void Rset_Colr_ShOn()
	{
		Set_Colr_ShOn(
		Get_Colr   ());
	}
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default void Mod_Colr_ShOn(Int1$1 Mod)
	{
		Set_Colr_ShOn(
			new Color(
				Mod.Int1$1(
		Get_Colr_ShOn().getRGB())));
	}
	@Lin_DclAr @Neds_Ovrid(NEds=Ok/*Maybe an inheritor will add more color, that should be initialised to main.*/) @Finishd(Is_Finishd=true)
	default void Init_Colr(Color Colr)
	{
		Set_Colr	 (Colr);
		Set_Colr_ShOn(Colr);
	}
}