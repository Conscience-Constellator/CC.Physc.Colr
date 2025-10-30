package CC.Encycloped.Abs.Scal.Physc.Colr;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

public
	class TSt_Colr_Itr
	implements Colr_Itr
{
	/*
	public static final Clas_Rap Class=Init_StRt(TSt_Colr_Itr.class,
		Clas_Rap.class);
	/*Dep ?done*/

	public Integer Colr=1069547520;
	public Integer Colr_2=0;
	public Integer Colr_3=-1;
	public boolean P=false;

	public boolean hasNext(){return true;}

	public Integer next()
	{
		this.P=!this.P;
		return this.Colr;
	}

	public TSt_Colr_Itr(int Colr){this.Colr=Colr;}

//	static{Init_Nd(TSt_Colr_Itr.class);}
}