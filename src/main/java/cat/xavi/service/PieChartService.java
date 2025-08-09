package cat.xavi.service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import cat.xavi.form.pojo.PieChartDao;
import cat.xavi.form.pojo.PieChartDao.KeyValue;

@Service
public class PieChartService {
	public ArrayList <KeyValue> getPieChartData() {
		return PieChartDao.getPieDataList();
	}
}
