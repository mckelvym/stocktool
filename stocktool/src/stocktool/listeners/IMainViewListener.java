package stocktool.listeners;

import java.util.EventListener;

import stocktool.events.CalculateBuyEvent;
import stocktool.events.CalculateSellEvent;

public interface IMainViewListener extends EventListener
{
	void calculateBuyClicked(CalculateBuyEvent p_Event);
	void calculateSellClicked(CalculateSellEvent p_Event);
}
