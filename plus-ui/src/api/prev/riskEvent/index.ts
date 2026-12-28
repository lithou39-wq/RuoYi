import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { RiskEventVO, RiskEventForm, RiskEventQuery } from '@/api/prev/riskEvent/types';

/**
 * 查询风险事件信息列表
 * @param query
 * @returns {*}
 */

export const listRiskEvent = (query?: RiskEventQuery): AxiosPromise<RiskEventVO[]> => {
  return request({
    url: '/prev/riskEvent/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询风险事件信息列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllRiskEvent = (query?: RiskEventQuery): AxiosPromise<RiskEventVO[]> => {
  return request({
    url: '/prev/riskEvent/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询风险事件信息详细
 * @param id
 */
export const getRiskEvent = (id: string | number): AxiosPromise<RiskEventVO> => {
  return request({
    url: '/prev/riskEvent/' + id,
    method: 'get'
  });
};

/**
 * 新增风险事件信息
 * @param data
 */
export const addRiskEvent = (data: RiskEventForm) => {
  return request({
    url: '/prev/riskEvent',
    method: 'post',
    data: data
  });
};

/**
 * 修改风险事件信息
 * @param data
 */
export const updateRiskEvent = (data: RiskEventForm) => {
  return request({
    url: '/prev/riskEvent',
    method: 'put',
    data: data
  });
};

/**
 * 删除风险事件信息
 * @param id
 */
export const delRiskEvent = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/riskEvent/' + id,
    method: 'delete'
  });
};
