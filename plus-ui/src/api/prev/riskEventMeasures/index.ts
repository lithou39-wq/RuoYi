import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { RiskEventMeasuresVO, RiskEventMeasuresForm, RiskEventMeasuresQuery } from '@/api/prev/riskEventMeasures/types';

/**
 * 查询风险管控措施数据列表
 * @param query
 * @returns {*}
 */

export const listRiskEventMeasures = (query?: RiskEventMeasuresQuery): AxiosPromise<RiskEventMeasuresVO[]> => {
  return request({
    url: '/prev/riskEventMeasures/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询风险管控措施数据列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllRiskEventMeasures = (query?: RiskEventMeasuresQuery): AxiosPromise<RiskEventMeasuresVO[]> => {
  return request({
    url: '/prev/riskEventMeasures/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询风险管控措施数据详细
 * @param id
 */
export const getRiskEventMeasures = (id: string | number): AxiosPromise<RiskEventMeasuresVO> => {
  return request({
    url: '/prev/riskEventMeasures/' + id,
    method: 'get'
  });
};

/**
 * 新增风险管控措施数据
 * @param data
 */
export const addRiskEventMeasures = (data: RiskEventMeasuresForm) => {
  return request({
    url: '/prev/riskEventMeasures',
    method: 'post',
    data: data
  });
};

/**
 * 修改风险管控措施数据
 * @param data
 */
export const updateRiskEventMeasures = (data: RiskEventMeasuresForm) => {
  return request({
    url: '/prev/riskEventMeasures',
    method: 'put',
    data: data
  });
};

/**
 * 删除风险管控措施数据
 * @param id
 */
export const delRiskEventMeasures = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/riskEventMeasures/' + id,
    method: 'delete'
  });
};
