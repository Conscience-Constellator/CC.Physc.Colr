package CC.Encycloped.Abs.Scal.Physc.Colr;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import java.util.concurrent.ThreadLocalRandom;

public
	class Shufl_List_Colr_Itr
	implements Colr_Itr
{
	/*
	public static final Clas_Rap Class=Init_StRt(Shufl_List_Colr_Itr.class,
		Clas_Rap.class);
	/*Dep ?done*/

	public int[] Colr_List;

	public boolean hasNext(){return this.Colr_List!=null&&this.Colr_List.length>0;}
	public Object next(){return this.Colr_List.length>1?this.Colr_List[ThreadLocalRandom.current().nextInt(0,Math.max(0,this.Colr_List.length-1))]:this.Colr_List[0];}

	public Shufl_List_Colr_Itr(int[] Colr_List)
	{this.Colr_List=Colr_List;}

//	static{Init_Nd(Shufl_List_Colr_Itr.class);}
}