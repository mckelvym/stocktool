package stocktool.models;

import java.util.ArrayList;
import java.util.EventListener;
import java.util.List;

import org.apache.log4j.Logger;

import stocktool.models.interfaces.IDefaultModel;

public class DefaultModel implements IDefaultModel
{
	private static final Logger			log	= Logger.getLogger(DefaultModel.class);
	private final List<EventListener>	m_Listeners;

	public DefaultModel(){
		m_Listeners = new ArrayList<EventListener>();
	}
	@Override
	public void addEventListener(EventListener p_Listener)
	{
		if (!m_Listeners.contains(p_Listener))
		{
			m_Listeners.add(p_Listener);
		}
	}

	@Override
	public void removeEventListener(EventListener p_Listener)
	{
		if (m_Listeners.contains(p_Listener))
		{
			m_Listeners.remove(p_Listener);
		}
	}

}
