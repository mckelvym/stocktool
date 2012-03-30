package stocktool.listeners;

import java.util.EventListener;

/**
 * Super interface that all view interfaces and model interfaces need
 * to implement so that the presenters can attach themselves as listeners.
 * @author mckelvym
 */
public interface IListenable
{
	/**
	 * Add the specified listener to the list of listeners used if it is not already contained in 
	 * the list.
	 * @param p_Listener
	 */
	void addEventListener(EventListener p_Listener);
	
	/**
	 * Remove the specified listener from the list of listeners used if it is not already contained
	 * in the list.
	 * @param p_Listener
	 */
	void removeEventListener(EventListener p_Listener);
}
