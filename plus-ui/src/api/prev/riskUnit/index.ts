import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { RiskUnitVO, RiskUnitForm, RiskUnitQuery } from '@/api/prev/riskUnit/types';

/**
 * 查询风险分析单元列表
 * @param query
 * @returns {*}
 */

export const listRiskUnit = (query?: RiskUnitQuery): AxiosPromise<RiskUnitVO[]> => {
  return request({
    url: '/prev/riskUnit/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询风险分析单元列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllRiskUnit = (query?: RiskUnitQuery): AxiosPromise<RiskUnitVO[]> => {
  return request({
    url: '/prev/riskUnit/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询风险分析单元详细
 * @param id
 */
export const getRiskUnit = (id: string | number): AxiosPromise<RiskUnitVO> => {
  return request({
    url: '/prev/riskUnit/' + id,
    method: 'get'
  });
};

/**
 * 新增风险分析单元
 * @param data
 */
export const addRiskUnit = (data: RiskUnitForm) => {
  return request({
    url: '/prev/riskUnit',
    method: 'post',
    data: data
  });
};

/**
 * 修改风险分析单元
 * @param data
 */
export const updateRiskUnit = (data: RiskUnitForm) => {
  return request({
    url: '/prev/riskUnit',
    method: 'put',
    data: data
  });
};

/**
 * 删除风险分析单元
 * @param id
 */
export const delRiskUnit = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/riskUnit/' + id,
    method: 'delete'
  });
};
