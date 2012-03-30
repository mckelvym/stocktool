package stocktool.listeners;

import java.util.EventListener;
import java.util.List;

import stocktool.events.CalculateBuyEvent;
import stocktool.events.CalculateSellEvent;

public class MainViewListenable
{
	public static void fireCalculateBuyClicked(final List<EventListener> p_Listeners,
			final CalculateBuyEvent p_Event)
	{
		for (int i = 0; i < p_Listeners.size(); i++)
		{
			if (p_Listeners.get(i) instanceof IMainViewListener)
			{
				((IMainViewListener) p_Listeners.get(i))
						.calculateBuyClicked(p_Event);
			}
		}
	}
	
	public static void fireCalculateSellClicked(final List<EventListener> p_Listeners,
			final CalculateSellEvent p_Event)
	{
		for (int i = 0; i < p_Listeners.size(); i++)
		{
			if (p_Listeners.get(i) instanceof IMainViewListener)
			{
				((IMainViewListener) p_Listeners.get(i))
						.calculateSellClicked(p_Event);
			}
		}
	}
}
