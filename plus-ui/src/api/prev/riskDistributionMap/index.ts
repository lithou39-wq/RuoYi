import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { RiskDistributionMapVO, RiskDistributionMapForm, RiskDistributionMapQuery } from '@/api/prev/riskDistributionMap/types';

/**
 * 查询风险分布图列表
 * @param query
 * @returns {*}
 */

export const listRiskDistributionMap = (query?: RiskDistributionMapQuery): AxiosPromise<RiskDistributionMapVO[]> => {
  return request({
    url: '/prev/riskDistributionMap/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询风险分布图详细
 * @param id
 */
export const getRiskDistributionMap = (id: string | number): AxiosPromise<RiskDistributionMapVO> => {
  return request({
    url: '/prev/riskDistributionMap/' + id,
    method: 'get'
  });
};

/**
 * 新增风险分布图
 * @param data
 */
export const addRiskDistributionMap = (data: RiskDistributionMapForm) => {
  return request({
    url: '/prev/riskDistributionMap',
    method: 'post',
    data: data
  });
};

/**
 * 修改风险分布图
 * @param data
 */
export const updateRiskDistributionMap = (data: RiskDistributionMapForm) => {
  return request({
    url: '/prev/riskDistributionMap',
    method: 'put',
    data: data
  });
};

/**
 * 删除风险分布图
 * @param id
 */
export const delRiskDistributionMap = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/riskDistributionMap/' + id,
    method: 'delete'
  });
};
