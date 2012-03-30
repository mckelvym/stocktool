package stocktool.events;

import java.text.DecimalFormat;
import java.util.EventObject;

public class SellResultEvent extends EventObject
{
	private static final long	serialVersionUID	= 4154730210005436837L;
	private final double		capitalDifference;
	private final double		purchasePrice;
	private final double		percentChange;
	private final DecimalFormat formatter;

	public SellResultEvent(final Object p_Source, final double p_PurchasePrice,
			final double p_CapitalDifference, final double p_PercentChange)
	{
		super(p_Source);
		purchasePrice = p_PurchasePrice;
		capitalDifference = p_CapitalDifference;
		percentChange = p_PercentChange;
		formatter  = new DecimalFormat("#.##");
	}

	/**
	 * @return the capitalDifference
	 */
	public double getCapitalDifference()
	{
		return capitalDifference;
	}
	
	/**
	 * @return the capitalDifference
	 */
	public String getCapitalDifferenceString()
	{
		return formatter.format(capitalDifference);
	}

	/**
	 * @return the purchasePrice
	 */
	public double getPurchasePrice()
	{
		return purchasePrice;
	}
	
	/**
	 * @return the purchasePrice
	 */
	public String getPurchasePriceString()
	{
		return formatter.format(purchasePrice);
	}

	/**
	 * @return the percentChange
	 */
	public double getPercentChange()
	{
		return percentChange;
	}
	
	/**
	 * @return the percentChange
	 */
	public String getPercentChangeString()
	{
		return formatter.format(percentChange);
	}
}
