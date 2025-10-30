package CC.Encycloped.Abs.Scal.Physc.Colr;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import java.util.concurrent.ThreadLocalRandom;

public class SprA_Itr implements Colr_Itr
{
	/*
	public static final Clas_Rap Class=Init_StRt(SprA_Itr.class,
		Clas_Rap.class);
	/*Dep ?done*/

	public Colr_Itr Colr;
	public int Rarity;

	public boolean hasNext(){return true;}

	public Integer next()
	{
		short p=(short)ThreadLocalRandom.current().nextInt();

		return null;
	}

	public SprA_Itr(Colr_Itr Colr,int Rarity)
	{
		this.Colr=Colr;
		this.Rarity=Rarity;
	}

//	static{Init_Nd(SprA_Itr.class);}
}