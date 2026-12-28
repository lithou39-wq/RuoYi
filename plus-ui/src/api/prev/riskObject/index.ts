import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { RiskObjectVO, RiskObjectForm, RiskObjectQuery } from '@/api/prev/riskObject/types';

/**
 * 查询风险分析对象列表
 * @param query
 * @returns {*}
 */

export const listRiskObject = (query?: RiskObjectQuery): AxiosPromise<RiskObjectVO[]> => {
  return request({
    url: '/prev/riskObject/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询风险分析对象列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllRiskObject = (query?: RiskObjectQuery): AxiosPromise<RiskObjectVO[]> => {
  return request({
    url: '/prev/riskObject/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询风险分析对象详细
 * @param id
 */
export const getRiskObject = (id: string | number): AxiosPromise<RiskObjectVO> => {
  return request({
    url: '/prev/riskObject/' + id,
    method: 'get'
  });
};

/**
 * 新增风险分析对象
 * @param data
 */
export const addRiskObject = (data: RiskObjectForm) => {
  return request({
    url: '/prev/riskObject',
    method: 'post',
    data: data
  });
};

/**
 * 修改风险分析对象
 * @param data
 */
export const updateRiskObject = (data: RiskObjectForm) => {
  return request({
    url: '/prev/riskObject',
    method: 'put',
    data: data
  });
};

/**
 * 删除风险分析对象
 * @param id
 */
export const delRiskObject = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/riskObject/' + id,
    method: 'delete'
  });
};
