package com.bank.Repositry;


import java.util.List;

import com.bank.models.TranscationInfo;

public interface TranscationRepositry
{

	void saveTranscation(TranscationInfo transcationInfo);
	void saveTranscationWithdrow(TranscationInfo transcationInfo);
	void saveTransferRecord(TranscationInfo transcationInfo);
	List<TranscationInfo> getAllStatement(int accountno);	
}
