package stocktool.events;

import java.util.EventObject;

public class CalculateBuyEvent extends EventObject
{
	private static final long	serialVersionUID	= 1285857994135558155L;
	private final double		capital;
	private final double		pricePerShare;
	private final double		targetPricePerShare;
	private final double		tradingFee;

	public CalculateBuyEvent(final Object p_Source, final double p_Capital,
			final double p_PricePerShare, final double p_TargetPricePerShare,
			final double p_TradingFee)
	{
		super(p_Source);
		capital = p_Capital;
		pricePerShare = p_PricePerShare;
		targetPricePerShare = p_TargetPricePerShare;
		tradingFee = p_TradingFee;
	}
	
	public CalculateBuyEvent(final Object p_Source, final String p_Capital,
			final String p_PricePerShare, final String p_TargetPricePerShare,
			final String p_TradingFee)
	{
		super(p_Source);
		capital = p_Capital.isEmpty()? 0.0 : Double.parseDouble(p_Capital);
		pricePerShare = p_PricePerShare.isEmpty()? 0.0 :  Double.parseDouble(p_PricePerShare);
		targetPricePerShare = p_TargetPricePerShare.isEmpty()? 0.0 : Double.parseDouble(p_TargetPricePerShare);
		tradingFee = p_TradingFee.isEmpty()? 0.0 : Double.parseDouble(p_TradingFee);
	}

	/**
	 * @return the capital
	 */
	public double getCapital()
	{
		return capital;
	}

	/**
	 * @return the pricePerShare
	 */
	public double getPricePerShare()
	{
		return pricePerShare;
	}

	/**
	 * @return the targetPricePerShare
	 */
	public double getTargetPricePerShare()
	{
		return targetPricePerShare;
	}

	/**
	 * @return the tradingFee
	 */
	public double getTradingFee()
	{
		return tradingFee;
	}
}
