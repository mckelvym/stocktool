package stocktool.views.interfaces;

import stocktool.events.BuyResultEvent;
import stocktool.events.SellResultEvent;
import stocktool.listeners.IListenable;

public interface IMainViewInterface extends IListenable
{
	void setError(String p_Message);
	
	void setInfo(String p_Message);
	
	void setBuyResult(BuyResultEvent p_Result);
	
	void setSellResult(SellResultEvent p_Result);
}
