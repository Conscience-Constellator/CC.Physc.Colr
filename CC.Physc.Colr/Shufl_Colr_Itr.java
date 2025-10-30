package CC.Encycloped.Abs.Scal.Physc.Colr;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

public class Shufl_Colr_Itr implements Colr_Itr
{
	/*
	public static final Clas_Rap Class=Init_StRt(Shufl_Colr_Itr.class,
		Clas_Rap.class);
	/*Dep ?done*/

	public boolean hasNext(){return true;}
	public Object next(){return Colr_Plus.Shufl_Colr_Int();}

	public Shufl_Colr_Itr()
	{}

//	static{Init_Nd(Shufl_Colr_Itr.class);}
}