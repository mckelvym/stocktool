package stocktool.controllers;

import org.apache.log4j.Logger;

import stocktool.events.BuyResultEvent;
import stocktool.events.CalculateBuyEvent;
import stocktool.events.CalculateSellEvent;
import stocktool.events.SellResultEvent;
import stocktool.listeners.IMainViewListener;
import stocktool.models.interfaces.IDefaultModel;
import stocktool.views.interfaces.IMainViewInterface;

public class MainController extends AbstractController implements
		IMainViewListener
{
	private static final Logger	log	= Logger.getLogger(MainController.class);
	private final IDefaultModel	m_Database;
	private IMainViewInterface	m_View;

	public MainController(final IMainViewInterface p_View,
			final IDefaultModel p_Model)
	{
		super(MainController.class.toString());
		m_Database = p_Model;
		m_View = p_View;

		startListening(this, m_View);
		startListening(this, m_Database);

		// uiRendered();
	}

	@Override
	public void calculateBuyClicked(final CalculateBuyEvent p_Event)
	{
		Double investmentAmount = Double.NaN;
		Double numberOfShares = Double.NaN;
		Double gainOrLoss = Double.NaN;
		Double percentChange = Double.NaN;

		try
		{
			investmentAmount = getValueIfNotZero(p_Event.getCapital()
					- p_Event.getTradingFee());
			numberOfShares = investmentAmount
					/ getValueIfNotZero(p_Event.getPricePerShare());
			gainOrLoss = Math.floor(numberOfShares)
					* p_Event.getTargetPricePerShare() - investmentAmount;
			percentChange = gainOrLoss / investmentAmount * 100;

			m_View.setBuyResult(new BuyResultEvent(this, numberOfShares,
					gainOrLoss, percentChange));
		}
		catch (final Exception error)
		{
			m_View.setError("One or more of the fields produced a divide by zero condition.");
		}
	}

	@Override
	public void calculateSellClicked(final CalculateSellEvent p_Event)
	{
		Double investmentPrice = Double.NaN;
		Double gainOrLoss = Double.NaN;
		Double percentChange = Double.NaN;

		try
		{
			investmentPrice = p_Event.getCapitalWorth()
					/ getValueIfNotZero(p_Event.getNumberOfShares());
			gainOrLoss = getValueIfNotZero(p_Event.getNumberOfShares())
					* p_Event.getTargetPricePerShare()
					- p_Event.getTradingFee() - p_Event.getCapitalWorth();
			percentChange = gainOrLoss
					/ getValueIfNotZero(p_Event.getCapitalWorth()) * 100;

			m_View.setSellResult(new SellResultEvent(this, investmentPrice,
					gainOrLoss, percentChange));
		}
		catch (final Exception error)
		{
			m_View.setError("One or more of the fields produced a divide by zero condition.");
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 */
	@Override
	public void dispose()
	{
		stopListening(this);
		m_View = null;
	}

	public Double getValueIfNotZero(final Double value) throws Exception
	{
		if (value < Double.MIN_NORMAL)
		{
			throw new Exception("Value cannot be zero.");
		}
		return value;
	}
}
