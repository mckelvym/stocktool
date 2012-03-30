package stocktool.controllers;

import java.util.ArrayList;
import java.util.EventListener;
import java.util.List;

import stocktool.listeners.IListenable;

/**
 * @author mckelvym
 *
 */
public abstract class AbstractController
{
	protected List<IListenable> m_Listenables;
	private String m_Name;	
	
	public AbstractController(String p_Name)
	{
		m_Name = p_Name;
		m_Listenables = new ArrayList<IListenable>();
	}
	
	public String getName()
	{
		return m_Name;
	}
	
	/**
	 * Stop listening to all listenable objects and remove any references to other objects.
	 */
	public abstract void dispose();

	/**
	 * Remove specified listener from all listenable items.
	 * @param p_Listener Object doing the listening.
	 */
	public void stopListening(EventListener p_Listener)
	{
		for (IListenable item : m_Listenables)
			item.removeEventListener(p_Listener);
	}
	
	/**
	 * Add specified listener to all listenable items.
	 * @param p_Listener Object doing the listening.
	 */
	public void startListening(EventListener p_Listener)
	{
		for (IListenable item : m_Listenables)
			item.addEventListener(p_Listener);
	}
	
	/**
	 * Add the specified listener to the specified listenable item, and add the item to the list.
	 * @param p_Listener Object doing the listening.
	 * @param p_Listenable Object being listened to.
	 */
	public void startListening(EventListener p_Listener, IListenable p_Listenable)
	{
		m_Listenables.add(p_Listenable);
		p_Listenable.addEventListener(p_Listener);
	}
}
